package irvine.oeis.a321;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A321022 The 100 terms of the cycle that A321021 goes into.
 * @author Georg Fischer, Gregory Morse
 */
public class A321022 extends FiniteSequence {

  /** Construct the sequence. */
  public A321022() {
    super(1, FINITE, new Z[0]);
    final A321021 seq = new A321021();
    final List<Z> terms = new ArrayList<>();
    final Map<List<Z>, Integer> seen = new HashMap<>();
    Z a = seq.next();
    Z b = seq.next();
    while (true) {
      final Integer start = seen.putIfAbsent(List.of(a, b), terms.size());
      if (start != null) {
        terms.subList(start, terms.size()).forEach(this::add);
        break;
      }
      terms.add(a);
      a = b;
      b = seq.next();
    }
  }
}
