package irvine.oeis.a258;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a078.A078719;

/**
 * A258145 Row lengths of the irregular array in A256598.
 * @author Gregory Morse
 */
public class A258145 extends LambdaSequence {

  /** Construct the sequence. */
  public A258145() {
    this(DirectSequence.forceCreate(1, new A078719()));
  }

  private A258145(final DirectSequence a078719) {
    super(0, n -> a078719.a(Z.TWO.multiply(n).add(1)));
  }
}
