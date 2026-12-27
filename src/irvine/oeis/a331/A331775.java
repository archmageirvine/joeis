package irvine.oeis.a331;

/**
 * A331775 a(n) = Sum_{-n&lt;i&lt;n, -n&lt;j&lt;n, gcd{i,j}=3} (n-|i|)*(n-|j|)/4.
 * @author Gregory Morse
 */
public class A331775 extends A331772 {

  /** Construct the sequence. */
  public A331775() {
    super(3, 4);
  }
}
