package irvine.oeis.a014;

/**
 * A014778 Numbers k equal to the number of 1's in the decimal digits of all numbers &lt;= k.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A014778 extends A014886 {

  /**
   * Construct the sequence.
   * @param digit nonzero decimal digit
   */
  public A014778(final int digit) {
    super(10, digit, true);
  }

  /** Construct the sequence. */
  public A014778() {
    this(1);
  }
}
