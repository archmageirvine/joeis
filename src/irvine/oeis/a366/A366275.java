package irvine.oeis.a366;

import irvine.oeis.a057.A057889;
import irvine.oeis.a163.A163511;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A366275 The Cat's tongue permutation: a(n) = A163511(A057889(n)).
 * @author Gregory Morse
 */
public class A366275 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A366275() {
    super(0, new A057889(), new A163511()::a);
  }
}
