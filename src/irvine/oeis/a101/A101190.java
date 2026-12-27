package irvine.oeis.a101;

/**
 * A101190 G.f.: A(x) = Sum_{n&gt;=0} a(n)/2^A005187(n) * x^n = lim_{n-&gt;oo} F(n)^(1/2^n) where F(n) is defined by F(n) = F(n-1)^2 + x^(2^n-1) for n &gt;= 1 with F(0) = 1.
 * @author Gregory Morse
 */
public class A101190 extends A101189 {

  /** Construct the sequence. */
  public A101190() {
    super(2, 2);
  }
}
