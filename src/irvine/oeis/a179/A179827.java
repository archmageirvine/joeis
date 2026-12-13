package irvine.oeis.a179;

import irvine.math.z.Z;
import irvine.oeis.Combiner;

/**
 * A179827 Modulo 2 sum of A179761 and A179762.
 * @author Gregory Morse
 */
public class A179827 extends Combiner {

  /** Construct the sequence. */
  public A179827() {
    super(new A179761(), new A179762(), Z::xor);
  }
}
