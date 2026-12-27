package irvine.oeis.a331;

/**
 * A331774 a(n) = Sum_{-n&lt;i&lt;n, -n&lt;j&lt;n, gcd{i,j}=3} (n-|i|)*(n-|j|).
 * @author Gregory Morse
 */
public class A331774 extends A331772 {

  /** Construct the sequence. */
  public A331774() {
    super(3, 1);
  }
}
