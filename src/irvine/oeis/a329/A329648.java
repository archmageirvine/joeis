package irvine.oeis.a329;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A329648 Let D = A014601(n) be the n-th positive integer congruent to 0 or 3 mod 4, then a(n) = b(D) := -Sum_{i=1..D} Kronecker(-D,i)*i, where Kronecker(-D,i) is the Kronecker symbol.
 * @author Gregory Morse
 */
public class A329648 extends LambdaSequence {

  /** Construct the sequence. */
  public A329648() {
    super(1, n ->
      Integers.SINGLETON.sum(1, Z.TWO.multiply(n).add(Z.valueOf(n).mod(Z.TWO)).longValueExact(),
        i -> Functions.KRONECKER.z(Z.TWO.multiply(n).add(Z.valueOf(n).mod(Z.TWO)).negate(), Z.valueOf(i))
        .multiply(i)).negate());
  }
}
