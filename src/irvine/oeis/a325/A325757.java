package irvine.oeis.a325;

import irvine.math.partition.FrequencyProfiles;
import irvine.oeis.a000.A000027;
import irvine.oeis.partition.PrimeIndexRows;

/**
 * A325757 Irregular triangle read by rows giving the frequency span of n.
 * @author Gregory Morse
 */
public class A325757 extends PrimeIndexRows {
  /** Construct the sequence. */
  public A325757() {
    super(1, new A000027(), FrequencyProfiles::span);
  }
}
