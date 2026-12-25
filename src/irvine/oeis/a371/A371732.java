package irvine.oeis.a371;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.base.BinaryIndexTransforms;

/**
 * A371732 Numbers n such that each binary index k (from row n of A048793) has the same sum of binary indices A029931(k).
 * @author Gregory Morse
 */
public class A371732 extends FilterSequence {

  /** Construct the sequence. */
  public A371732() {
    super(1, new A000027(), BinaryIndexTransforms::equalIndexSums);
  }
}
