package irvine.oeis.a191;

import irvine.oeis.gf.EgfSequence;

/**
 * A191277 Expansion of e.g.f. 1/(1 - sinh(x)*cosh(x)).
 *
 * E.g.f.: 1/(1-sinh(x)*cosh(x))
 * @author Georg Fischer
 */
public class A191277 extends EgfSequence {

  /** Construct the sequence. */
  public A191277() {
    super(0, "1/(1-(sinh(x)*cosh(x)))");
  }
}
