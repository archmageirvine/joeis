package irvine.oeis.a319;

import irvine.oeis.Combiner;
import irvine.oeis.a000.A000837;
import irvine.oeis.transform.MobiusTransformSequence;

/**
 * A319179 Number of integer partitions of n that are relatively prime but not aperiodic. Number of integer partitions of n that are aperiodic but not relatively prime.
 * @author Gregory Morse
 */
public class A319179 extends Combiner {

  /** Construct the sequence. */
  public A319179() {
    super(1, new A000837().skip(1), new MobiusTransformSequence(0, new A000837(), 1).skip(1), SUBTRACT);
  }
}
