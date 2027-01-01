package irvine.oeis.a357;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a018.A018900;

/**
 * A357840 Numbers k in A018900 with arithmetic derivative k' (A003415) in A018900.
 * @author Gregory Morse
 */
public class A357840 extends FilterSequence {

  /** Construct the sequence. */
  public A357840() {
    super(1, new A018900(), n -> Functions.ARD.z(n).bitCount() == 2);
  }
}
