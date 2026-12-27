package irvine.oeis.a230;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a229.A229941;

/**
 * A230400 Numbers n such that n = abc = 2(ab+ac+bc) for some positive integers a,b,c.
 * @author Georg Fischer, Gregory Morse
 */
public class A230400 extends FiniteSequence {

  /** Construct the sequence. */
  public A230400() {
    super(1, FINITE, new Z[0]);
    final A229941 triples = new A229941();
    final TreeSet<Z> products = new TreeSet<>();
    Z a;
    while ((a = triples.next()) != null) {
      products.add(a.multiply(triples.next()).multiply(triples.next()));
    }
    for (final Z n : products) {
      add(n);
    }
  }
}
