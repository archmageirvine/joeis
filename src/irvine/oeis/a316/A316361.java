package irvine.oeis.a316;

import irvine.oeis.FermiDiracHeinzSequence;

/**
 * A316361 FDH numbers of strict integer partitions such that not every distinct subset has a different average.
 * @author Gregory Morse
 */
public class A316361 extends FermiDiracHeinzSequence {

  /** Construct the sequence. */
  public A316361() {
    super(p -> !A316313.distinctAverages(p));
  }
}
