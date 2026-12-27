package irvine.oeis.a108;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A108997 Coordination sequence for the 120-cell: number of vertices n steps away from a given vertex on the regular 120-cell (hecatonicosachoron or {5,3,3}).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A108997 extends FiniteSequence {

  // Fundamental weight coordinates for H4 (diagram 5,3,3), storing a+b*phi
  // as two successive entries. The first bond has weight phi, phi^2 = phi+1.
  private static List<Integer> reflect(final List<Integer> v, final int i) {
    final List<Integer> w = new ArrayList<>(v);
    final int a = v.get(i);
    final int b = v.get(i + 1);
    w.set(i, -a);
    w.set(i + 1, -b);
    for (int j = i - 2; j <= i + 2; j += 4) {
      if (j >= 0 && j < v.size()) {
        w.set(j, v.get(j) + (i + j == 2 ? b : a));
        w.set(j + 1, v.get(j + 1) + (i + j == 2 ? a + b : b));
      }
    }
    return w;
  }

  /**
   * Construct the sequence.
   * @param node ringed node of the Coxeter diagram
   */
  protected A108997(final int node) {
    super(0, FINITE, new Z[0]);
    final List<Integer> start = new ArrayList<>(Collections.nCopies(8, 0));
    start.set(2 * node, 1);
    // Generate the orbit of a directed edge under the simple reflections.
    final Map<List<Integer>, Set<List<Integer>>> graph = new HashMap<>();
    final Queue<List<List<Integer>>> queue = new ArrayDeque<>();
    queue.add(List.of(start, reflect(start, 2 * node)));
    while (!queue.isEmpty()) {
      final List<List<Integer>> edge = queue.remove();
      if (graph.computeIfAbsent(edge.get(0), k -> new HashSet<>()).add(edge.get(1))) {
        for (int i = 0; i < 8; i += 2) {
          queue.add(List.of(reflect(edge.get(0), i), reflect(edge.get(1), i)));
        }
      }
    }
    Set<List<Integer>> layer = Collections.singleton(start);
    while (!layer.isEmpty()) {
      add(Z.valueOf(layer.size()));
      final Set<List<Integer>> next = new HashSet<>();
      for (final List<Integer> v : layer) {
        next.addAll(graph.remove(v));
      }
      next.retainAll(graph.keySet());
      layer = next;
    }
  }

  /** Construct the sequence. */
  public A108997() {
    this(0);
  }
}
