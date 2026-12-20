package irvine.oeis.a005;

import irvine.oeis.gf.IntegerGfSequence;

/**
 * A005223 Number of Dyck paths of knight moves.
 * @author Sean A. Irvine
 */
public class A005223 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A005223() {
    super(0, SQ.subtract(SQ.one(), SQ.divide(SQ.one(), A005222.paths())));
  }
}
