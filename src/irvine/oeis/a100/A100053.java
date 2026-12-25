package irvine.oeis.a100;

import irvine.math.z.Z;
import irvine.oeis.ca.Cellular1DAutomaton;

/**
 * A100053 Maximum run of white (or OFF) cells in generation n of the Rule 30 elementary cellular automaton.
 * @author Gregory Morse
 */
public class A100053 extends Cellular1DAutomaton {

  /** Construct the sequence. */
  public A100053() {
    super(30);
  }

  @Override
  public Z next() {
    int longest = 0;
    int run = 0;
    final String row = toBinaryString();
    for (int k = 0; k < row.length(); ++k) {
      run = row.charAt(k) == '0' ? run + 1 : 0;
      longest = Math.max(longest, run);
    }
    computeNextRow();
    return Z.valueOf(longest);
  }
}
