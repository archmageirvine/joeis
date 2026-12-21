package irvine.oeis.a382;

import irvine.math.z.Z;
import irvine.oeis.CompositionParts;
import irvine.oeis.HeinzWords;

/**
 * A382857 Number of ways to permute the prime indices of n so that the run-lengths are all equal.
 * @author Gregory Morse
 */
public class A382857 extends HeinzWords {

  // The empty word accounts for both a(0) and a(1).
  /** Construct the sequence. */
  public A382857() {
    super(0, p -> p.length == 0 ? new Z[] {Z.ONE, Z.ONE} : new Z[] {equalRuns(CompositionParts.runLengths(p))});
  }
}
