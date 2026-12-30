package irvine.oeis.a124;

import irvine.math.function.Functions;
import irvine.oeis.DirectSequence;
import irvine.oeis.a002.A002260;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A124148 Fibonacci triangle read by rows; the triangles below read by rows. Analog of A124171.
 * @author Gregory Morse
 */
public class A124148 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A124148() {
    this(DirectSequence.create(new A002260()));
  }

  private A124148(final DirectSequence column) {
    super(1, new A124171(), k -> Functions.FIBONACCI.z(column.a(k)));
  }
}
