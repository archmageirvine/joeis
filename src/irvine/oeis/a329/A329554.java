package irvine.oeis.a329;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a120.A120944;

/**
 * A329554 Smallest MM-number of a set of n nonempty sets with no singletons.
 * @author Gregory Morse
 */
public class A329554 extends LambdaSequence {

  /** Construct the sequence. */
  public A329554() {
    this(DirectSequence.forceCreate(1, new A120944()));
  }

  private A329554(final DirectSequence a120944) {
    super(0, n ->
      Integers.SINGLETON.product(1, n, i -> Functions.PRIME.z(a120944.a(Z.valueOf(i)))));
  }
}
