package irvine.oeis.a090;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A090557 a(n) = phi(A090556(n)).
 * @author Gregory Morse
 */
public class A090557 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A090557() {
    super(1, new A090556(), k -> Functions.PHI.z(k));
  }
}
