package irvine.oeis.a332;

import irvine.oeis.a108.A108548;
import irvine.oeis.a163.A163511;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A332817 a(n) = A108548(A163511(n)).
 * @author Gregory Morse
 */
public class A332817 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A332817() {
    this(new A108548());
  }

  private A332817(final A108548 value) {
    super(0, new A163511(), value::a);
  }
}
