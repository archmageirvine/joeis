package irvine.oeis.a372;

import irvine.oeis.a371.A371092;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A372445 a(n) = A371092(A372443(n)).
 * @author Gregory Morse
 */
public class A372445 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A372445() {
    super(0, new A372443(), new A371092()::a);
  }
}
