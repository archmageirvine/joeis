package irvine.oeis.a362;

import java.util.NavigableSet;

import irvine.math.z.InverseUnitary;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A362229 a(n) is the largest m such that uphi(m) = n, where uphi is the unitary totient function (A047994), or a(n) = 0 if no such m exists.
 * @author Gregory Morse
 */
public class A362229 extends LambdaSequence {

  /** Construct the sequence. */
  public A362229() {
    super(1, n -> {
      final NavigableSet<Z> values = InverseUnitary.phi(Z.valueOf(n));
      return values.isEmpty() ? Z.ZERO : values.last();
    });
  }
}
