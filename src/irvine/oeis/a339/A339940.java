package irvine.oeis.a339;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a356.A356871;

/**
 * A339940 Primitive coreful abundant numbers: coreful abundant numbers having no coreful abundant aliquot divisor.
 * @author Gregory Morse
 */
public class A339940 extends FilterSequence {

  /** Construct the sequence. */
  public A339940() {
    super(1, new A356871(), n -> {
      // Coreful abundance is ordinary abundance of n/rad(n), hence
      // is preserved by multiplication. It suffices to test n/p.
      final Z t = n.divide(Functions.RAD.z(n));
      for (final Z p : Jaguar.factor(t).toZArray()) {
        if (Predicates.ABUNDANT.is(t.divide(p))) {
          return false;
        }
      }
      return true;
    });
  }
}
