package irvine.oeis.a351;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005408;

/**
 * A351562
 * @author Gregory Morse
 */
public class A351562 extends FilterSequence {

  /** Construct the sequence. */
  public A351562() {
    super(1, new A005408(), n -> COMPOSITE.test(n) && Functions.SIGMA1.z(n).mod(3) == 2 * n.mod(3) % 3);
  }
}
