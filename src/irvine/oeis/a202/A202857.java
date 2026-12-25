package irvine.oeis.a202;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.ca.BinaryIntegerAutomaton;

/**
 * A202857 Value of the one-dimensional radius 2 totalistic 2-color cellular automaton rule 20 after 1 step, with initial condition n.
 * @author Gregory Morse
 */
public class A202857 extends Sequence1 {
  private static final Z RULE = Z.valueOf(0x69969668L);
  private long mN;

  @Override
  public Z next() {
    final Z seed = Z.valueOf(++mN);
    final Z value = BinaryIntegerAutomaton.local(seed.shiftLeft(4), 5, RULE);
    return value.isZero() ? Z.ZERO : value.shiftRight(value.getLowestSetBit());
  }
}
