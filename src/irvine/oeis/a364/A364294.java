package irvine.oeis.a364;

/**
 * A364294 Difference k - A163511(k) computed for those odd numbers k for which the difference is nonnegative.
 * @author Gregory Morse
 */
public class A364294 extends DoudnaRankFilter {

  /** Construct the sequence. */
  public A364294() {
    super(Rule.ODD_MIRROR_DIFFERENCE);
  }
}
