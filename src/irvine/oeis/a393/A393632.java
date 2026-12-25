package irvine.oeis.a393;

import irvine.math.z.Z;
import irvine.oeis.ca.Code10Automaton;

/**
 * A393632 a(n) is the number of contiguous OFF cells around the center column after n steps of the Code 10 1-D cellular automaton, when started from a single ON cell.
 * @author Gregory Morse
 */
public class A393632 extends Code10Automaton {

  @Override
  public Z next() {
    final int center = generation() * 2;
    int half = 0;
    while (!row().testBit(center + half)) {
      ++half;
    }
    step();
    return Z.valueOf(Math.max(0, 2L * half - 1));
  }
}
