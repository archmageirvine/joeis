package irvine.oeis.a164;

import irvine.oeis.a064.A064413;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A164912 Dual EKG: a(n) = A008619(A064413(n) - 1).
 * @author Gregory Morse
 */
public class A164912 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A164912() {
    super(1, new A064413(), t -> t.add(1).divide2());
  }
}
