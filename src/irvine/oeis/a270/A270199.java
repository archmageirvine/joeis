package irvine.oeis.a270;

import irvine.oeis.RecursiveRankPermutation;
import irvine.oeis.a269.A269389;
import irvine.oeis.a269.A269399;

/**
 * A270199
 * @author Gregory Morse
 */
public class A270199 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A270199() {
    super(1, new A269389().skip(1), terms(new A269399()), terms(new A269389().skip(1)), Recurse.BOTH);
  }
}
