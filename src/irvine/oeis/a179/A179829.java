package irvine.oeis.a179;

import irvine.math.z.Z;
import irvine.oeis.Combiner;

/**
 * A179829 Modulo 2 sum of A179762 and A179763.
 * @author Gregory Morse
 */
public class A179829 extends Combiner {

  /** Construct the sequence. */
  public A179829() {
    super(new A179762(), new A179763(), Z::xor);
  }
}
