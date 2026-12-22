package irvine.oeis.a369;

import irvine.oeis.a372.A372257;
import irvine.oeis.base.MorphismTransform;

/**
 * A369989 Infinite word formed by expanding terms of A372257 by the map h : 0 -&gt; {1,0,1}, 1 -&gt; {1,0,0,1}, 2 -&gt; {1,0,0,0,1}, 3 -&gt; {1,0,0,0,0,1}.
 * @author Gregory Morse
 */
public class A369989 extends MorphismTransform {

  /** Construct the sequence. */
  public A369989() {
    super(0, new A372257(), "0->101,1->1001,2->10001,3->100001");
  }
}
