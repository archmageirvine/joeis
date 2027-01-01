package irvine.oeis.a129;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A129540 Triangular numbers T such that T+10 is the next prime after T.
 * @author Gregory Morse
 */
public class A129540 extends FilterSequence {

  /** Construct the sequence. */
  public A129540() {
    super(1, new A000217(), n -> Functions.NEXT_PRIME.z(n).equals(n.add(10)));
  }
}
