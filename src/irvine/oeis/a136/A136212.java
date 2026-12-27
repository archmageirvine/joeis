package irvine.oeis.a136;

/**
 * A136212 Triple factorial array, read by antidiagonals, where row n+1 is generated from row n by first removing terms in row n at positions {[m*(m+5)/6], m &gt;= 0} and then taking partial sums, starting with all 1's in row 0.
 * @author Gregory Morse
 */
public class A136212 extends A136217 {

  /** Construct the sequence. */
  public A136212() {
    super(m -> m * (m + 5) / 6);
  }
}
