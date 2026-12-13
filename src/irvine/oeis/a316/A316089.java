package irvine.oeis.a316;

import irvine.math.group.UnitGroup;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A316089 Number of ordered (k_1, k_2, ..., k_r) such that (Z/nZ)* is isomorphic to C_{k_1} X C_{k_2} X ... X C_{k_r}. Here (Z/nZ)* is the multiplicative group of integers modulo n, r = rank((Z/nZ)*).
 * @author Gregory Morse
 */
public class A316089 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A316089() {
    super(new A000027(), UnitGroup::orderedFactorTuples);
  }
}
