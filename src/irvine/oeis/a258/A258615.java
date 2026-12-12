package irvine.oeis.a258;

import irvine.math.group.UnitGroup;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A258615 The order of the group Aut(Z/nZ)*, or the number of automorphisms of (Z/nZ)*.
 * @author Gregory Morse
 */
public class A258615 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A258615() {
    super(new A000027(), UnitGroup::automorphisms);
  }
}
