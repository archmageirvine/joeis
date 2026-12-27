package irvine.oeis.a240;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a171.A171979;

/**
 * A240302 Number of partitions of n such that (maximal multiplicity of parts) &gt; (multiplicity of the maximal part).
 * @author Gregory Morse
 */
public class A240302 extends Sequence0 {

  private final A171979 mSeq = new A171979();
  private int mN = -1;

  @Override
  public Z next() {
    return Functions.PARTITIONS.z(++mN).subtract(mSeq.next());
  }
}
