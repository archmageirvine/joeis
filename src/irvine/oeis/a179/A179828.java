package irvine.oeis.a179;

import irvine.math.z.Z;
import irvine.oeis.Combiner;

/**
 * A179828 Modulo 2 sum of A179761 and A179763.
 * @author Gregory Morse
 */
public class A179828 extends Combiner {

  /** Construct the sequence. */
  public A179828() {
    super(new A179761(), new A179763(), Z::xor);
  }
}
