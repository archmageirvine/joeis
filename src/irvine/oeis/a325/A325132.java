package irvine.oeis.a325;

import irvine.math.function.Functions;
import irvine.oeis.a403.A403988;

/**
 * A325132 Number of integer partitions of n where the multiplicity of each part k is at least prime(k).
 * @author Gregory Morse
 */
public class A325132 extends A403988 {

  @Override
  protected boolean accept(final int part, final int copies) {
    return copies >= Functions.PRIME.l(part);
  }
}
