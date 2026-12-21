package irvine.oeis.a288;

import irvine.oeis.LambdaSequence;

/**
 * A288539 Number of Dyck paths of semilength n such that at least one positive level has no peaks.
 * @author Gregory Morse
 */
public class A288539 extends LambdaSequence {

  /**
   * Construct a column of A288387.
   * @param k minimum number of peaks
   */
  protected A288539(final int k) {
    this(k, new A288387());
  }

  private A288539(final int k, final A288387 table) {
    super(k, n -> table.a(n, k));
  }

  /** Construct the sequence. */
  public A288539() {
    this(0);
  }
}
