package irvine.oeis.a117;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

import java.util.TreeSet;

/**
 * A117827 A117830 sorted and duplicates removed.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A117827 extends FiniteSequence {

  private static TreeSet<Z> cycle() {
    final TreeSet<Z> terms = new TreeSet<>();
    Z t = Z.FIVE;
    while (terms.add(t)) {
      t = Functions.REVERSE.z(t).add(4);
    }
    return terms;
  }

  /** Construct the sequence. */
  public A117827() {
    super(1, FINITE, cycle());
  }
}
