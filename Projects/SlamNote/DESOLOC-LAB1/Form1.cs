using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.Windows.Forms;

namespace DESOLOC_LAB1
{
    public partial class Form1 : Form
    {
        public Form1()
        {
            InitializeComponent();
        }

        private void button1_Click(object sender, EventArgs e)
        {
            Form2 var = new Form2();

            var.label15.Text = textBox1.Text;
            var.label16.Text = textBox2.Text;
            var.label17.Text = textBox3.Text;
            var.label18.Text = textBox4.Text;

            var.label19.Text = textBox5.Text;
            var.label20.Text = textBox6.Text;
            var.label21.Text = textBox7.Text;
            var.label22.Text = textBox8.Text;

            var.label23.Text = textBox9.Text;
            var.label24.Text = textBox10.Text;
            var.label25.Text = textBox11.Text;

            var.Show();
        }
    }
}
