package irvine.oeis.a221;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A221670 Seven numbers whose squares are among the entries in a 3 x 3 magic square.
 * @author Georg Fischer, Gregory Morse
 */
public class A221670 extends FiniteSequence {

  /** Construct the sequence. */
  public A221670() {
    super(1, FINITE, new Z[0]);
    final TreeSet<Z> roots = new TreeSet<>();
    for (final Z value : new A221669().getInitTerms()) {
      if (value.isSquare()) {
        roots.add(value.sqrt());
      }
    }
    roots.forEach(this::add);
  }
}
