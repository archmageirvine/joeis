package irvine.oeis.a282;

import irvine.math.group.UnitGroup;
import irvine.math.z.Z;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A282625 Number of cyclic groups in the total direct product factorization of the multiplicative group of integers modulo n, for n &gt;= 1.
 * @author Gregory Morse
 */
public class A282625 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A282625() {
    super(new A000027(), n -> Z.valueOf(Math.max(1, UnitGroup.elementaryDivisors(n).size())));
  }
}
