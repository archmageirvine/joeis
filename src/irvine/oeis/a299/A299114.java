package irvine.oeis.a299;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a244.A244055;

/**
 * A299114 Number of sides of a face of an Archimedean solid.
 * @author Georg Fischer, Gregory Morse
 */
public class A299114 extends FiniteSequence {

  /** Construct the sequence. */
  public A299114() {
    super(1, FINITE, new Z[0]);
    // The Platonic face sizes p also occur on Archimedean solids;
    // truncation adds the 2p-gons.
    final TreeSet<Z> sides = new TreeSet<>();
    final A244055 faces = new A244055();
    Z p;
    while ((p = faces.next()) != null) {
      sides.add(p);
      sides.add(p.multiply2());
    }
    for (final Z n : sides) {
      add(n);
    }
  }
}
