package irvine.oeis.a400;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a300.A300251;
import irvine.oeis.transform.DivisorFoldSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A400831 a(n) = Product_{d|n} A276086(A300251(d)), where A300251 is M\u00f6bius transform of arithmetic derivative and A276086 is the primorial base exp-function.
 * @author Gregory Morse
 */
public class A400831 extends DivisorFoldSequence {

  /** Construct the sequence. */
  public A400831() {
    this(DirectSequence.create(1, new SimpleTransformSequence(1, new A300251(), x -> Functions.PRIMORIAL_BASE_EXP.z(x))));
  }

  private A400831(final DirectSequence seq) {
    super(1, Z.ONE, Z::multiply, (n, d) -> seq.a(d));
  }
}
