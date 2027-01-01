package irvine.oeis.a135;

import java.util.NavigableSet;

import irvine.math.z.InverseUnitary;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A135347 An inverse of the unitary totient function A047994.
 * @author Gregory Morse
 */
public class A135347 extends LambdaSequence {

  /** Construct the sequence. */
  public A135347() {
    super(1, n -> {
      final NavigableSet<Z> values = InverseUnitary.phi(Z.valueOf(n));
      return values.isEmpty() ? Z.NEG_ONE : values.first();
    });
  }
}
