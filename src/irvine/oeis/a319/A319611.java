package irvine.oeis.a319;

import irvine.math.z.Z;
import irvine.oeis.a226.A226482;

/**
 * A319611 a(n) is the number of gaps in the n-th generation of the rule-30 1D cellular automaton started from a single ON.
 * @author Gregory Morse
 */
public class A319611 extends A226482 {

  @Override
  public Z next() {
    return super.next().subtract(1).divide2();
  }
}
