package irvine.oeis.a136;

/**
 * A136213 Triple factorial triangle, read by rows of 3n(n+1)/2+1 terms, where row n+1 is generated from row n by first inserting zeros in row n at positions {[m*(m+5)/6], m=0..3n-1} and then taking partial sums, starting with a '1' in row 0.
 * @author Gregory Morse
 */
public class A136213 extends A136218 {

  /** Construct the sequence. */
  public A136213() {
    super(m -> m * (m + 5) / 6, false);
  }
}
