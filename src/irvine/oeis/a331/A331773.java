package irvine.oeis.a331;

/**
 * A331773 a(n) = Sum_{-n&lt;i&lt;n, -n&lt;j&lt;n, gcd{i,j}=2} (n-|i|)*(n-|j|)/8.
 * @author Gregory Morse
 */
public class A331773 extends A331772 {

  /** Construct the sequence. */
  public A331773() {
    super(2, 8);
  }
}
