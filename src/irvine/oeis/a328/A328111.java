package irvine.oeis.a328;

import irvine.math.z.Z;
import irvine.oeis.Combiner;
import irvine.oeis.a080.A080069;
import irvine.oeis.a267.A267357;

/**
 * A328111 a(n) = A080069(n) OR A267357(n).
 * @author Gregory Morse
 */
public class A328111 extends Combiner {

  /** Construct the sequence. */
  public A328111() {
    super(new A080069(), new A267357(), Z::or);
  }
}
