package irvine.oeis.a106;

import irvine.oeis.recur.HolonomicRecurrence;

/**
 * A106651 c(n) = number of c-nets on n vertices.
 * @author Gregory Morse
 */
public class A106651 extends HolonomicRecurrence {

  /** Construct the sequence. */
  public A106651() {
    // Theorem 2 of Bodirsky, Groepl, Johannsen and Kang, with n-10 as variable.
    super(3, "[[0],[42147840,49975296,19267584,2408448],[291529728,269461504,83615232,8692736],"
      + "[533308032,435701440,119431200,11026784],[259749888,220560168,59988636,5361276],"
      + "[-45552288,-9821452,1941468,418816],[-16057320,-11696062,-2582841,-180467],"
      + "[5063688,2370408,367734,18930],[-255024,-99918,-13041,-567]]",
      "[1,1,7,73,879,11713,167423,2519937]", 10);
  }
}
