package irvine.oeis.a318;

import irvine.oeis.a000.A000027;
import irvine.oeis.a046.A046523;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;
import irvine.oeis.transform.UnitGroupLabels;

/**
 * A318892 Filter sequence combining the prime signature of n (A046523) with A289625.
 * @author Gregory Morse
 */
public class A318892 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A318892() {
    super(1, new A046523(), new UnitGroupLabels(1, new A000027(), false));
  }
}
