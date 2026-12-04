using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.Windows.Forms;

namespace Desoloc_Lab3
{
    public partial class Form2 : Form
    {
        public Form2()
        {
            InitializeComponent();
        }

        private void label2_Click(object sender, EventArgs e)
        {

        }

        private void button1_Click(object sender, EventArgs e)
        {
            Form2 var = new Form2();
            
            int gradeMath = Convert.ToInt32(textBox1.Text);
            int gradeEnglish = Convert.ToInt32(textBox2.Text);
            int gradeScience = Convert.ToInt32(textBox3.Text);

            double aveGrade = (gradeMath + gradeEnglish + gradeScience) / 3;
            label9.Text = aveGrade.ToString();

            String result;

            if(aveGrade >= 90 && aveGrade <= 100)
                result = ("EXCELLENT");   
            
            else if (aveGrade >= 85 && aveGrade <= 89)
                result = ("VERY GOOD");

            else if (aveGrade >= 75 && aveGrade <= 84)
               result = ("PASSED");

            else
                result = ("FAILED");

            label11.Text = result.ToString();
        }

        private void label9_Click(object sender, EventArgs e)
        {

        }

        private void Form2_Load(object sender, EventArgs e)
        {

        }
    }
}
