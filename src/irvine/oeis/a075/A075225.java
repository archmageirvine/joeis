package irvine.oeis.a075;

import irvine.oeis.a060.A060691;
import irvine.oeis.gf.IntegerGfSequence;

/**
 * A075225 Expansion of 2-AGM(1,1-8x) (where AGM denotes the arithmetic-geometric mean).
 * @author Sean A. Irvine
 */
public class A075225 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A075225() {
    super(0, SQ.subtract(SQ.add(SQ.one(), SQ.one()), new A060691().s()));
  }
}
