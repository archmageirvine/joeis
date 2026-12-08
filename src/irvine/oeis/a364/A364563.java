package irvine.oeis.a364;

/**
 * A364563 Difference k - A005940(k) computed for those odd numbers k for which the difference is nonnegative.
 * @author Gregory Morse
 */
public class A364563 extends DoudnaRankFilter {

  /** Construct the sequence. */
  public A364563() {
    super(Rule.ODD_DIFFERENCE);
  }
}
