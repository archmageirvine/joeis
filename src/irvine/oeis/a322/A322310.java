package irvine.oeis.a322;

import java.util.HashMap;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.InverseEuler;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A322310 a(n) = Product_{d|n, d+1 is prime} A008578(1+[Sum_{i=0..A286561(n,1+d)} A320000((n/d)/((1+d)^i), 1+d)]). Here A286561(n,k) gives the k-valuation of n (for k &gt; 1).
 * @author Gregory Morse
 */
public class A322310 extends LambdaSequence {

  /** Construct the sequence. */
  public A322310() {
    super(1, n -> {
      // Group the inverse totients by least prime factor.
      final Map<Z, Integer> counts = new HashMap<>();
      for (final Z m : InverseEuler.inversePhi(n)) {
        counts.merge(Functions.LPF.z(m), 1, Integer::sum);
      }
      Z product = Z.ONE;
      for (final int count : counts.values()) {
        product = product.multiply(Functions.PRIME.z(count));
      }
      return product;
    }, 3);
  }
}
