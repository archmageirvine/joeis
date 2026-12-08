package irvine.oeis.a324;

import irvine.oeis.a003.A003961;
import irvine.oeis.a005.A005940;
import irvine.oeis.transform.DirichletInverseFunction;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A324336 a(n) = A323893(A005940(1+n)).
 * @author Gregory Morse
 */
public class A324336 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A324336() {
    this(new A003961());
  }

  private A324336(final A003961 shift) {
    super(0, new A005940(), new DirichletInverseFunction(v -> shift.a(v).add(1).divide2())::a);
  }
}
