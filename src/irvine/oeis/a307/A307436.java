package irvine.oeis.a307;

import irvine.math.group.MinimumUnitGroupModulus;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A307436
 * @author Gregory Morse
 */
public class A307436 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A307436() {
    super(new A000027(), n -> MinimumUnitGroupModulus.doubleSubgroup(n.multiply2()));
  }
}
